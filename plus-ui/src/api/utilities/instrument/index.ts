import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { InstrumentVO, InstrumentForm, InstrumentQuery } from '@/api/utilities/instrument/types';

/**
 * 查询公用工程仪信息列表
 * @param query
 * @returns {*}
 */

export const listInstrument = (query?: InstrumentQuery): AxiosPromise<InstrumentVO[]> => {
  return request({
    url: '/utilities/instrument/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询公用工程仪信息列表(全部)
 * @param query
 * @returns {*}
 */
export const listAllInstrument = (query?: InstrumentQuery): AxiosPromise<InstrumentVO[]> => {
  return request({
    url: '/utilities/instrument/listAll',
    method: 'get',
    params: query
  });
};

/**
 * 查询公用工程仪信息详细
 * @param id
 */
export const getInstrument = (id: string | number): AxiosPromise<InstrumentVO> => {
  return request({
    url: '/utilities/instrument/' + id,
    method: 'get'
  });
};

/**
 * 新增公用工程仪信息
 * @param data
 */
export const addInstrument = (data: InstrumentForm) => {
  return request({
    url: '/utilities/instrument',
    method: 'post',
    data: data
  });
};

/**
 * 修改公用工程仪信息
 * @param data
 */
export const updateInstrument = (data: InstrumentForm) => {
  return request({
    url: '/utilities/instrument',
    method: 'put',
    data: data
  });
};

/**
 * 删除公用工程仪信息
 * @param id
 */
export const delInstrument = (id: string | number | Array<string | number>) => {
  return request({
    url: '/utilities/instrument/' + id,
    method: 'delete'
  });
};
