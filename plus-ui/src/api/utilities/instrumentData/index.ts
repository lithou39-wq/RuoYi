import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { InstrumentDataVO, InstrumentDataForm, InstrumentDataQuery } from '@/api/utilities/instrumentData/types';

/**
 * 查询公用工程数据在线检测列表
 * @param query
 * @returns {*}
 */

export const listInstrumentData = (query?: InstrumentDataQuery): AxiosPromise<InstrumentDataVO[]> => {
  return request({
    url: '/utilities/instrumentData/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询公用工程数据在线检测详细
 * @param id
 */
export const getInstrumentData = (id: string | number): AxiosPromise<InstrumentDataVO> => {
  return request({
    url: '/utilities/instrumentData/' + id,
    method: 'get'
  });
};

/**
 * 新增公用工程数据在线检测
 * @param data
 */
export const addInstrumentData = (data: InstrumentDataForm) => {
  return request({
    url: '/utilities/instrumentData',
    method: 'post',
    data: data
  });
};

/**
 * 修改公用工程数据在线检测
 * @param data
 */
export const updateInstrumentData = (data: InstrumentDataForm) => {
  return request({
    url: '/utilities/instrumentData',
    method: 'put',
    data: data
  });
};

/**
 * 删除公用工程数据在线检测
 * @param id
 */
export const delInstrumentData = (id: string | number | Array<string | number>) => {
  return request({
    url: '/utilities/instrumentData/' + id,
    method: 'delete'
  });
};
