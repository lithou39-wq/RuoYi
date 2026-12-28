import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { EmeAccidenttResubmitVO, EmeAccidenttResubmitForm, EmeAccidenttResubmitQuery } from '@/api/eme/emeAccidenttResubmit/types';

/**
 * 查询事故续报记录列表
 * @param query
 * @returns {*}
 */

export const listEmeAccidenttResubmit = (query?: EmeAccidenttResubmitQuery): AxiosPromise<EmeAccidenttResubmitVO[]> => {
  return request({
    url: '/eme/emeAccidenttResubmit/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询事故续报记录详细
 * @param id
 */
export const getEmeAccidenttResubmit = (id: string | number): AxiosPromise<EmeAccidenttResubmitVO> => {
  return request({
    url: '/eme/emeAccidenttResubmit/' + id,
    method: 'get'
  });
};

/**
 * 新增事故续报记录
 * @param data
 */
export const addEmeAccidenttResubmit = (data: EmeAccidenttResubmitForm) => {
  return request({
    url: '/eme/emeAccidenttResubmit',
    method: 'post',
    data: data
  });
};

/**
 * 修改事故续报记录
 * @param data
 */
export const updateEmeAccidenttResubmit = (data: EmeAccidenttResubmitForm) => {
  return request({
    url: '/eme/emeAccidenttResubmit',
    method: 'put',
    data: data
  });
};

/**
 * 删除事故续报记录
 * @param id
 */
export const delEmeAccidenttResubmit = (id: string | number | Array<string | number>) => {
  return request({
    url: '/eme/emeAccidenttResubmit/' + id,
    method: 'delete'
  });
};
